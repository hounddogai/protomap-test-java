package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;

/** The record of a legacy policy breach summary and its current status. */
public final class LegacyPolicyBreachSummary {
    private String code;
    private final String label;
    private int windowDays;
    private final double principal;
    private final boolean archived;
    private int version;
    private final double budget;
    private final double ceiling;
    private LegacyPolicyBreachSummaryStatus status;

    public LegacyPolicyBreachSummary(
            String code,
            String label,
            int windowDays,
            double principal,
            boolean archived,
            int version,
            double budget,
            double ceiling,
            LegacyPolicyBreachSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.principal = principal;
        this.archived = archived;
        this.version = version;
        this.budget = budget;
        this.ceiling = ceiling;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LegacyPolicyBreachSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPolicyBreachSummaryStatus status) {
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

    public boolean canMoveTo(LegacyPolicyBreachSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyPolicyBreachSummaryStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyPolicyBreachSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy policy breach summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round((principal + (double) version) * 100.0) / 100.0;
    }

    public LegacyPolicyBreachSummary copy() {
        return new LegacyPolicyBreachSummary(
                code,
                label,
                windowDays,
                principal,
                archived,
                version,
                budget,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
