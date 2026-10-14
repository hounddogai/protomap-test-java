package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;

/** A distribution record as the distribution team keeps it. */
public final class DistributionRecord {
    private String code;
    private String name;
    private String costCenter;
    private final String invoiceRef;
    private final String source;
    private int retries;
    private double discount;
    private final int attempts;
    private final boolean archived;
    private DistributionRecordStatus status;

    public DistributionRecord(
            String code,
            String name,
            String costCenter,
            String invoiceRef,
            String source,
            int retries,
            double discount,
            int attempts,
            boolean archived,
            DistributionRecordStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.source = source;
        this.retries = retries;
        this.discount = discount;
        this.attempts = attempts;
        this.archived = archived;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isArchived() {
        return archived;
    }

    public DistributionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionRecordStatus status) {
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

    public boolean canMoveTo(DistributionRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == DistributionRecordStatus.REVOKED || next == DistributionRecordStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DistributionRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "distribution record", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) retries + (double) attempts) * 100.0) / 100.0;
    }

    public DistributionRecord copy() {
        return new DistributionRecord(
                code,
                name,
                costCenter,
                invoiceRef,
                source,
                retries,
                discount,
                attempts,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
