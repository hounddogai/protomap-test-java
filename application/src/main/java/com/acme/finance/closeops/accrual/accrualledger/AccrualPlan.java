package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One accrual plan, with what the planners need to act on it. */
public final class AccrualPlan {
    private final String code;
    private final String name;
    private final double score;
    private final String locale;
    private final Map<String, String> attributes;
    private final String country;
    private AccrualPlanStatus status;

    public AccrualPlan(
            String code,
            String name,
            double score,
            String locale,
            Map<String, String> attributes,
            String country,
            AccrualPlanStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.locale = locale;
        this.attributes = attributes;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public String getLocale() {
        return locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public AccrualPlanStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualPlanStatus status) {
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

    public boolean canMoveTo(AccrualPlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AccrualPlanStatus.RESOLVED || next == AccrualPlanStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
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

    public void moveTo(AccrualPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return score;
    }

    public AccrualPlan copy() {
        return new AccrualPlan(code, name, score, locale, attributes, country, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
