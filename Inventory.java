import java.util.ArrayList;

public class Inventory 
{
    private ArrayList<Item> items;
	
	public Inventory()
	{
        items = new ArrayList<>();
    }
	
	public void addItem(Item item) 
	{
        items.add(item);
    }

    public void removeItem(String id) 
	{
        Item found = null;
        for (Item item : items) 
		{
            if (item.getItemId().equalsIgnoreCase(id)) 
			{
                found = item;
                break;
            }
        }
        if (found != null) 
		{
            items.remove(found);
            System.out.println("Item removed");
        } 
		else 
		{
            System.out.println("Item not found");
        }
    }

}
