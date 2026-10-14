package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;

/** One pending withholding baseline, with what the planners need to act on it. */
public final class PendingWithholdingBaseline {
    private String code;
    private final String title;
    private final double amount;
    private int updatedAt;
    private final String country;
    private double threshold;
    private final String locale;
    private final String fiscalPeriod;
    private final String channel;
    private PendingWithholdingBaselineStatus status;

    public PendingWithholdingBaseline(
            String code,
            String title,
            double amount,
            int updatedAt,
            String country,
            double threshold,
            String locale,
            String fiscalPeriod,
            String channel,
            PendingWithholdingBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.updatedAt = updatedAt;
        this.country = country;
        this.threshold = threshold;
        this.locale = locale;
        this.fiscalPeriod = fiscalPeriod;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCountry() {
        return country;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getLocale() {
        return locale;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChannel() {
        return channel;
    }

    public PendingWithholdingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PendingWithholdingBaselineStatus status) {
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

    public boolean canMoveTo(PendingWithholdingBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PendingWithholdingBaselineStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PendingWithholdingBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingWithholdingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending withholding baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending withholding baseline", code);
    }

    public double projectedTotal() {
        return Math.round((threshold - (double) updatedAt) * 100.0) / 100.0;
    }

    public PendingWithholdingBaseline copy() {
        return new PendingWithholdingBaseline(
                code,
                title,
                amount,
                updatedAt,
                country,
                threshold,
                locale,
                fiscalPeriod,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
