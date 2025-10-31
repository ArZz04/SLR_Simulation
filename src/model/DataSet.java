package model;

import java.util.ArrayList;
import java.util.List;

public class DataSet {
    private List<DataPoint> data;

    public DataSet() {
        data = new ArrayList<>();

        data.add(new DataPoint(23, 651));
        data.add(new DataPoint(26, 762));
        data.add(new DataPoint(30, 856));
        data.add(new DataPoint(34, 1063));
        data.add(new DataPoint(43, 1190));
        data.add(new DataPoint(48, 1298));
        data.add(new DataPoint(52, 1421));
        data.add(new DataPoint(57, 1440));
        data.add(new DataPoint(58, 1518));
    }

    public List<DataPoint> getData() {
        return data;
    }

    public int size() {
        return data.size();
    }
}
