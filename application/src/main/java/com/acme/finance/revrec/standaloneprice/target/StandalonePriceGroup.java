package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.text.Text;

/** The record of a standalone price group and its current status. */
public final class StandalonePriceGroup {
    private final String code;
    private final String name;
    private final double amount;
    private final String label;
    private int version;
    private final int windowDays;
    private final double maximum;
    private final double discount;
    private StandalonePriceGroupStatus status;

    public StandalonePriceGroup(
            String code,
            String name,
            double amount,
            String label,
            int version,
            int windowDays,
            double maximum,
            double discount,
            StandalonePriceGroupStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.label = label;
        this.version = version;
        this.windowDays = windowDays;
        this.maximum = maximum;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getDiscount() {
        return discount;
    }

    public StandalonePriceGroupStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceGroupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((discount - amount) * 100.0) / 100.0;
    }

    public StandalonePriceGroup copy() {
        return new StandalonePriceGroup(code, name, amount, label, version, windowDays, maximum, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
