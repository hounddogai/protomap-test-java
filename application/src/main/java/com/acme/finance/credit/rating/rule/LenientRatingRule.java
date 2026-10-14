package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;

/** One lenient rating rule, with what the planners need to act on it. */
public final class LenientRatingRule {
    private final String code;
    private final String name;
    private final double minimum;
    private final String timezone;
    private final String region;
    private LenientRatingRuleStatus status;

    public LenientRatingRule(
            String code,
            String name,
            double minimum,
            String timezone,
            String region,
            LenientRatingRuleStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.timezone = timezone;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public LenientRatingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRatingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientRatingRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == LenientRatingRuleStatus.SUSPENDED || next == LenientRatingRuleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientRatingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient rating rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return minimum;
    }

    public LenientRatingRule copy() {
        return new LenientRatingRule(code, name, minimum, timezone, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
