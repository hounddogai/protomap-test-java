package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.text.Text;

/** The record of a statutory return forecast and its current status. */
public final class StatutoryReturnForecast {
    private final String code;
    private String title;
    private int expiresAt;
    private int windowDays;
    private final double discount;
    private final String fiscalPeriod;
    private String checksum;
    private double approvalLimit;
    private final int attempts;
    private final double principal;
    private final int sequence;
    private StatutoryReturnForecastStatus status;

    public StatutoryReturnForecast(
            String code,
            String title,
            int expiresAt,
            int windowDays,
            double discount,
            String fiscalPeriod,
            String checksum,
            double approvalLimit,
            int attempts,
            double principal,
            int sequence,
            StatutoryReturnForecastStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.checksum = checksum;
        this.approvalLimit = approvalLimit;
        this.attempts = attempts;
        this.principal = principal;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getSequence() {
        return sequence;
    }

    public StatutoryReturnForecastStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnForecastStatus status) {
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

    public boolean canMoveTo(StatutoryReturnForecastStatus next) {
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
                return next == StatutoryReturnForecastStatus.REVOKED;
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

    public void moveTo(StatutoryReturnForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) attempts + (double) sequence) * 100.0) / 100.0;
    }

    public StatutoryReturnForecast copy() {
        return new StatutoryReturnForecast(
                code,
                title,
                expiresAt,
                windowDays,
                discount,
                fiscalPeriod,
                checksum,
                approvalLimit,
                attempts,
                principal,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
