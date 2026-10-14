package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.text.Text;

/** The record of a fallback credit line profile and its current status. */
public final class FallbackCreditLineProfile {
    private String code;
    private String label;
    private final boolean approved;
    private int version;
    private final String locale;
    private final double minimum;
    private final String segment;
    private int priority;
    private double budget;
    private FallbackCreditLineProfileStatus status;

    public FallbackCreditLineProfile(
            String code,
            String label,
            boolean approved,
            int version,
            String locale,
            double minimum,
            String segment,
            int priority,
            double budget,
            FallbackCreditLineProfileStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.version = version;
        this.locale = locale;
        this.minimum = minimum;
        this.segment = segment;
        this.priority = priority;
        this.budget = budget;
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

    public boolean isApproved() {
        return approved;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSegment() {
        return segment;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public FallbackCreditLineProfileStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCreditLineProfileStatus status) {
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

    public boolean canMoveTo(FallbackCreditLineProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackCreditLineProfileStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FallbackCreditLineProfileStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackCreditLineProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback credit line profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((budget + (double) version) * 100.0) / 100.0;
    }

    public FallbackCreditLineProfile copy() {
        return new FallbackCreditLineProfile(
                code,
                label,
                approved,
                version,
                locale,
                minimum,
                segment,
                priority,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
