package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.text.Text;

/** A adaptive filing schedule. Its code is unique within a tenant. */
public final class AdaptiveFilingSchedule {
    private String code;
    private String label;
    private final double rate;
    private final String invoiceRef;
    private String ownerId;
    private final int valueDate;
    private int createdAt;
    private final String externalRef;
    private final double weight;
    private AdaptiveFilingScheduleStatus status;

    public AdaptiveFilingSchedule(
            String code,
            String label,
            double rate,
            String invoiceRef,
            String ownerId,
            int valueDate,
            int createdAt,
            String externalRef,
            double weight,
            AdaptiveFilingScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.invoiceRef = invoiceRef;
        this.ownerId = ownerId;
        this.valueDate = valueDate;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRate() {
        return rate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public AdaptiveFilingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveFilingScheduleStatus status) {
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

    public boolean canMoveTo(AdaptiveFilingScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AdaptiveFilingScheduleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveFilingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive filing schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((rate - (double) valueDate) * 100.0) / 100.0;
    }

    public AdaptiveFilingSchedule copy() {
        return new AdaptiveFilingSchedule(
                code,
                label,
                rate,
                invoiceRef,
                ownerId,
                valueDate,
                createdAt,
                externalRef,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
