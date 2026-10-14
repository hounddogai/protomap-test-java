package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card digest and its current status. */
public final class PurchaseCardDigest {
    private String code;
    private final String name;
    private String externalRef;
    private int capacity;
    private final double budget;
    private double ceiling;
    private final String channel;
    private final boolean archived;
    private final boolean active;
    private final int retries;
    private PurchaseCardDigestStatus status;

    public PurchaseCardDigest(
            String code,
            String name,
            String externalRef,
            int capacity,
            double budget,
            double ceiling,
            String channel,
            boolean archived,
            boolean active,
            int retries,
            PurchaseCardDigestStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.capacity = capacity;
        this.budget = budget;
        this.ceiling = ceiling;
        this.channel = channel;
        this.archived = archived;
        this.active = active;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getBudget() {
        return budget;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public int getRetries() {
        return retries;
    }

    public PurchaseCardDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((ceiling + budget) * 100.0) / 100.0;
    }

    public PurchaseCardDigest copy() {
        return new PurchaseCardDigest(
                code,
                name,
                externalRef,
                capacity,
                budget,
                ceiling,
                channel,
                archived,
                active,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
