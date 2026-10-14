package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;

/** A lenient policy breach forecast. Its code is unique within a tenant. */
public final class LenientPolicyBreachForecast {
    private String code;
    private final String label;
    private int createdAt;
    private int windowDays;
    private final String checksum;
    private final double cost;
    private final double ratio;
    private String title;
    private final double margin;
    private final String counterparty;
    private LenientPolicyBreachForecastStatus status;

    public LenientPolicyBreachForecast(
            String code,
            String label,
            int createdAt,
            int windowDays,
            String checksum,
            double cost,
            double ratio,
            String title,
            double margin,
            String counterparty,
            LenientPolicyBreachForecastStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.checksum = checksum;
        this.cost = cost;
        this.ratio = ratio;
        this.title = title;
        this.margin = margin;
        this.counterparty = counterparty;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public double getRatio() {
        return ratio;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public LenientPolicyBreachForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPolicyBreachForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientPolicyBreachForecastStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LenientPolicyBreachForecastStatus.REOPENED;
            }
            case REOPENED -> {
                return next == LenientPolicyBreachForecastStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientPolicyBreachForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient policy breach forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round(ratio * (double) windowDays * 100.0) / 100.0;
    }

    public LenientPolicyBreachForecast copy() {
        return new LenientPolicyBreachForecast(
                code,
                label,
                createdAt,
                windowDays,
                checksum,
                cost,
                ratio,
                title,
                margin,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
