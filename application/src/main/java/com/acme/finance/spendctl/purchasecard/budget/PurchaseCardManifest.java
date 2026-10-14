package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card manifest and its current status. */
public final class PurchaseCardManifest {
    private final String code;
    private String label;
    private double cost;
    private final double rate;
    private final int limit;
    private int capacity;
    private String channel;
    private final double amount;
    private PurchaseCardManifestStatus status;

    public PurchaseCardManifest(
            String code,
            String label,
            double cost,
            double rate,
            int limit,
            int capacity,
            String channel,
            double amount,
            PurchaseCardManifestStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.rate = rate;
        this.limit = limit;
        this.capacity = capacity;
        this.channel = channel;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getRate() {
        return rate;
    }

    public int getLimit() {
        return limit;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getAmount() {
        return amount;
    }

    public PurchaseCardManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardManifestStatus status) {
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

    public boolean canMoveTo(PurchaseCardManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round((cost - amount) * 100.0) / 100.0;
    }

    public PurchaseCardManifest copy() {
        return new PurchaseCardManifest(code, label, cost, rate, limit, capacity, channel, amount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
