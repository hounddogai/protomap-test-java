package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.text.Text;

/** A weighted provision summary. Its code is unique within a tenant. */
public final class WeightedProvisionSummary {
    private final String code;
    private final String title;
    private final double cost;
    private final String name;
    private final String ledgerCode;
    private final int valueDate;
    private final String invoiceRef;
    private final int graceDays;
    private int createdAt;
    private WeightedProvisionSummaryStatus status;

    public WeightedProvisionSummary(
            String code,
            String title,
            double cost,
            String name,
            String ledgerCode,
            int valueDate,
            String invoiceRef,
            int graceDays,
            int createdAt,
            WeightedProvisionSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.graceDays = graceDays;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public WeightedProvisionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedProvisionSummaryStatus status) {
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

    public boolean canMoveTo(WeightedProvisionSummaryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedProvisionSummaryStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WeightedProvisionSummaryStatus.COMPLETED || next == WeightedProvisionSummaryStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedProvisionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted provision summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) createdAt - (double) graceDays) * 100.0) / 100.0;
    }

    public WeightedProvisionSummary copy() {
        return new WeightedProvisionSummary(
                code,
                title,
                cost,
                name,
                ledgerCode,
                valueDate,
                invoiceRef,
                graceDays,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
