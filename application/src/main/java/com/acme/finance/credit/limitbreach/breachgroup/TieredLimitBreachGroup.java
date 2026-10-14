package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.text.Text;

/** A tiered limit breach group. Its code is unique within a tenant. */
public final class TieredLimitBreachGroup {
    private final String code;
    private String label;
    private String country;
    private final String title;
    private double threshold;
    private int attempts;
    private final String entityCode;
    private TieredLimitBreachGroupStatus status;

    public TieredLimitBreachGroup(
            String code,
            String label,
            String country,
            String title,
            double threshold,
            int attempts,
            String entityCode,
            TieredLimitBreachGroupStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.title = title;
        this.threshold = threshold;
        this.attempts = attempts;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public TieredLimitBreachGroupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLimitBreachGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredLimitBreachGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TieredLimitBreachGroupStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredLimitBreachGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered limit breach group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered limit breach group", code);
    }

    public double netValue() {
        return Math.round(((double) attempts - threshold) * 100.0) / 100.0;
    }

    public TieredLimitBreachGroup copy() {
        return new TieredLimitBreachGroup(code, label, country, title, threshold, attempts, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
