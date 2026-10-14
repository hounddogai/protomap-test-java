package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;

/** A tiered period close audit. Its code is unique within a tenant. */
public final class TieredPeriodCloseAudit {
    private final String code;
    private final String label;
    private int updatedAt;
    private final double interestRate;
    private final double rate;
    private final String region;
    private final String locale;
    private final int capacity;
    private final String ledgerCode;
    private final String phone;
    private final String invoiceRef;
    private TieredPeriodCloseAuditStatus status;

    public TieredPeriodCloseAudit(
            String code,
            String label,
            int updatedAt,
            double interestRate,
            double rate,
            String region,
            String locale,
            int capacity,
            String ledgerCode,
            String phone,
            String invoiceRef,
            TieredPeriodCloseAuditStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
        this.rate = rate;
        this.region = region;
        this.locale = locale;
        this.capacity = capacity;
        this.ledgerCode = ledgerCode;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getRate() {
        return rate;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getPhone() {
        return phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public TieredPeriodCloseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPeriodCloseAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredPeriodCloseAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredPeriodCloseAuditStatus.DONE || next == TieredPeriodCloseAuditStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredPeriodCloseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered period close audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered period close audit", code);
    }

    public double projectedVolume() {
        return Math.round((interestRate - (double) updatedAt) * 100.0) / 100.0;
    }

    public TieredPeriodCloseAudit copy() {
        return new TieredPeriodCloseAudit(
                code,
                label,
                updatedAt,
                interestRate,
                rate,
                region,
                locale,
                capacity,
                ledgerCode,
                phone,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
