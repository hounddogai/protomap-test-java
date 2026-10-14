package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;

/** A batched reconciliation request. Its code is unique within a tenant. */
public final class BatchedReconciliationRequest {
    private final String code;
    private final String name;
    private String unit;
    private double taxRate;
    private String contactEmail;
    private final String currency;
    private final String title;
    private BatchedReconciliationRequestStatus status;

    public BatchedReconciliationRequest(
            String code,
            String name,
            String unit,
            double taxRate,
            String contactEmail,
            String currency,
            String title,
            BatchedReconciliationRequestStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.taxRate = taxRate;
        this.contactEmail = contactEmail;
        this.currency = currency;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTitle() {
        return title;
    }

    public BatchedReconciliationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReconciliationRequestStatus status) {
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

    public boolean canMoveTo(BatchedReconciliationRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedReconciliationRequestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedReconciliationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched reconciliation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return taxRate;
    }

    public BatchedReconciliationRequest copy() {
        return new BatchedReconciliationRequest(code, name, unit, taxRate, contactEmail, currency, title, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
