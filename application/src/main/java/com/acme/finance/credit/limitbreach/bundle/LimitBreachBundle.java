package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;

/** A limit breach bundle as the limit breach team keeps it. */
public final class LimitBreachBundle {
    private String code;
    private String label;
    private final String ledgerCode;
    private final double cost;
    private final String title;
    private double threshold;
    private final String timezone;
    private final int retries;
    private LimitBreachBundleStatus status;

    public LimitBreachBundle(
            String code,
            String label,
            String ledgerCode,
            double cost,
            String title,
            double threshold,
            String timezone,
            int retries,
            LimitBreachBundleStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.title = title;
        this.threshold = threshold;
        this.timezone = timezone;
        this.retries = retries;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getRetries() {
        return retries;
    }

    public LimitBreachBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachBundleStatus status) {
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

    public boolean canMoveTo(LimitBreachBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LimitBreachBundleStatus.DONE || next == LimitBreachBundleStatus.FAILED;
            }
            case DONE -> {
                return next == LimitBreachBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round((cost - threshold) * 100.0) / 100.0;
    }

    public LimitBreachBundle copy() {
        return new LimitBreachBundle(code, label, ledgerCode, cost, title, threshold, timezone, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
