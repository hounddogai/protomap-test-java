package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;

/** A primary filing exception. Its code is unique within a tenant. */
public final class PrimaryFilingException {
    private String code;
    private String label;
    private double threshold;
    private final String costCenter;
    private final double amount;
    private String channel;
    private final double rate;
    private int startsAt;
    private final String externalRef;
    private final double taxRate;
    private final int bookingDate;
    private PrimaryFilingExceptionStatus status;

    public PrimaryFilingException(
            String code,
            String label,
            double threshold,
            String costCenter,
            double amount,
            String channel,
            double rate,
            int startsAt,
            String externalRef,
            double taxRate,
            int bookingDate,
            PrimaryFilingExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.costCenter = costCenter;
        this.amount = amount;
        this.channel = channel;
        this.rate = rate;
        this.startsAt = startsAt;
        this.externalRef = externalRef;
        this.taxRate = taxRate;
        this.bookingDate = bookingDate;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getRate() {
        return rate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public PrimaryFilingExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryFilingExceptionStatus status) {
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

    public boolean canMoveTo(PrimaryFilingExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimaryFilingExceptionStatus.REVOKED || next == PrimaryFilingExceptionStatus.EXPIRED;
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

    public void moveTo(PrimaryFilingExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary filing exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "primary filing exception", code);
    }

    public double projectedTotal() {
        return Math.round((amount - taxRate) * 100.0) / 100.0;
    }

    public PrimaryFilingException copy() {
        return new PrimaryFilingException(
                code,
                label,
                threshold,
                costCenter,
                amount,
                channel,
                rate,
                startsAt,
                externalRef,
                taxRate,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
