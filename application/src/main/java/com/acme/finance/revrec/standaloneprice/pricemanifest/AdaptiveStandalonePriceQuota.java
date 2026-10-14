package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;

/** A adaptive standalone price quota as the standalone price team keeps it. */
public final class AdaptiveStandalonePriceQuota {
    private final String code;
    private final String name;
    private final String source;
    private final double maximum;
    private final String invoiceRef;
    private final boolean active;
    private final int capacity;
    private final double budget;
    private final boolean visible;
    private AdaptiveStandalonePriceQuotaStatus status;

    public AdaptiveStandalonePriceQuota(
            String code,
            String name,
            String source,
            double maximum,
            String invoiceRef,
            boolean active,
            int capacity,
            double budget,
            boolean visible,
            AdaptiveStandalonePriceQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
        this.active = active;
        this.capacity = capacity;
        this.budget = budget;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isVisible() {
        return visible;
    }

    public AdaptiveStandalonePriceQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveStandalonePriceQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveStandalonePriceQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveStandalonePriceQuotaStatus.APPROVED || next == AdaptiveStandalonePriceQuotaStatus.REJECTED;
            }
            case APPROVED -> {
                return next == AdaptiveStandalonePriceQuotaStatus.REJECTED || next == AdaptiveStandalonePriceQuotaStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveStandalonePriceQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive standalone price quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((double) capacity * budget * 100.0) / 100.0;
    }

    public AdaptiveStandalonePriceQuota copy() {
        return new AdaptiveStandalonePriceQuota(
                code,
                name,
                source,
                maximum,
                invoiceRef,
                active,
                capacity,
                budget,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
