package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.text.Text;

/** A standalone price slot as the standalone price team keeps it. */
public final class StandalonePriceSlot {
    private final String code;
    private String name;
    private String category;
    private double minimum;
    private String description;
    private final String title;
    private StandalonePriceSlotStatus status;

    public StandalonePriceSlot(
            String code,
            String name,
            String category,
            double minimum,
            String description,
            String title,
            StandalonePriceSlotStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.minimum = minimum;
        this.description = description;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public StandalonePriceSlotStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StandalonePriceSlotStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == StandalonePriceSlotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public StandalonePriceSlot copy() {
        return new StandalonePriceSlot(code, name, category, minimum, description, title, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
