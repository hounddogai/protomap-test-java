package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.text.Text;

/** A standalone price override as the standalone price team keeps it. */
public final class StandalonePriceOverride {
    private final String code;
    private String title;
    private final int sequence;
    private int capacity;
    private int quantity;
    private double maximum;
    private final String summary;
    private String category;
    private StandalonePriceOverrideStatus status;

    public StandalonePriceOverride(
            String code,
            String title,
            int sequence,
            int capacity,
            int quantity,
            double maximum,
            String summary,
            String category,
            StandalonePriceOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.capacity = capacity;
        this.quantity = quantity;
        this.maximum = maximum;
        this.summary = summary;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getSequence() {
        return sequence;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getSummary() {
        return summary;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public StandalonePriceOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceOverrideStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StandalonePriceOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) capacity + maximum) * 100.0) / 100.0;
    }

    public StandalonePriceOverride copy() {
        return new StandalonePriceOverride(
                code,
                title,
                sequence,
                capacity,
                quantity,
                maximum,
                summary,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
