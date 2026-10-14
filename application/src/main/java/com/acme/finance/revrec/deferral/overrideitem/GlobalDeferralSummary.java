package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;

/** A global deferral summary as the deferral team keeps it. */
public final class GlobalDeferralSummary {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private final String category;
    private final String entityCode;
    private final int retries;
    private final String costCenter;
    private int version;
    private final int quantity;
    private final int valueDate;
    private final boolean pinned;
    private GlobalDeferralSummaryStatus status;

    public GlobalDeferralSummary(
            String code,
            String title,
            String invoiceRef,
            String category,
            String entityCode,
            int retries,
            String costCenter,
            int version,
            int quantity,
            int valueDate,
            boolean pinned,
            GlobalDeferralSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.category = category;
        this.entityCode = entityCode;
        this.retries = retries;
        this.costCenter = costCenter;
        this.version = version;
        this.quantity = quantity;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public GlobalDeferralSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDeferralSummaryStatus status) {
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

    public boolean canMoveTo(GlobalDeferralSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == GlobalDeferralSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalDeferralSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global deferral summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedValue() {
        return Math.round((double) version * (double) quantity * 100.0) / 100.0;
    }

    public GlobalDeferralSummary copy() {
        return new GlobalDeferralSummary(
                code,
                title,
                invoiceRef,
                category,
                entityCode,
                retries,
                costCenter,
                version,
                quantity,
                valueDate,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
