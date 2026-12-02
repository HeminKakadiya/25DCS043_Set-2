package kitchen.model;

public class ItemUnavailableException extends Exception
{
    public ItemUnavailableException(String item)
    {
        super(item + "item is not available.");
    }
}