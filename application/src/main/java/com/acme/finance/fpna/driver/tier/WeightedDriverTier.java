package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;

/** The record of a weighted driver tier and its current status. */
public final class WeightedDriverTier {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private final String checksum;
    private final double interestRate;
    private final String summary;
    private final double amount;
    private final String fiscalPeriod;
    private WeightedDriverTierStatus status;

    public WeightedDriverTier(
            String code,
            String title,
            String invoiceRef,
            String checksum,
            double interestRate,
            String summary,
            double amount,
            String fiscalPeriod,
            WeightedDriverTierStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.checksum = checksum;
        this.interestRate = interestRate;
        this.summary = summary;
        this.amount = amount;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getChecksum() {
        return checksum;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public double getAmount() {
        return amount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public WeightedDriverTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedDriverTierStatus status) {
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

    public boolean canMoveTo(WeightedDriverTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedDriverTierStatus.GRANTED || next == WeightedDriverTierStatus.REVOKED;
            }
            case GRANTED -> {
                return next == WeightedDriverTierStatus.REVOKED || next == WeightedDriverTierStatus.EXPIRED;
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

    public void moveTo(WeightedDriverTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted driver tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round((amount - interestRate) * 100.0) / 100.0;
    }

    public WeightedDriverTier copy() {
        return new WeightedDriverTier(
                code,
                title,
                invoiceRef,
                checksum,
                interestRate,
                summary,
                amount,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
