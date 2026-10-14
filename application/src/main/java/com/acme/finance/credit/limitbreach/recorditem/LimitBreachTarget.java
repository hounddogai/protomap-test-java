package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A limit breach target as the limit breach team keeps it. */
public final class LimitBreachTarget {
    private final String code;
    private final String name;
    private String counterparty;
    private final int retries;
    private final String locale;
    private final double rate;
    private final List<String> tags;
    private final int priority;
    private final double fxRate;
    private LimitBreachTargetStatus status;

    public LimitBreachTarget(
            String code,
            String name,
            String counterparty,
            int retries,
            String locale,
            double rate,
            List<String> tags,
            int priority,
            double fxRate,
            LimitBreachTargetStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.retries = retries;
        this.locale = locale;
        this.rate = rate;
        this.tags = tags;
        this.priority = priority;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getRetries() {
        return retries;
    }

    public String getLocale() {
        return locale;
    }

    public double getRate() {
        return rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getPriority() {
        return priority;
    }

    public double getFxRate() {
        return fxRate;
    }

    public LimitBreachTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachTargetStatus status) {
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

    public boolean canMoveTo(LimitBreachTargetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == LimitBreachTargetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LimitBreachTargetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(fxRate * (double) priority * 100.0) / 100.0;
    }

    public LimitBreachTarget copy() {
        return new LimitBreachTarget(code, name, counterparty, retries, locale, rate, tags, priority, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
