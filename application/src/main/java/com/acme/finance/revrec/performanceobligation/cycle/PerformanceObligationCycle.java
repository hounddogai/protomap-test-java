package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A performance obligation cycle as the performance obligation team keeps it. */
public final class PerformanceObligationCycle {
    private final String code;
    private final String title;
    private final String currency;
    private final double weight;
    private final String description;
    private final Map<String, String> attributes;
    private final String ownerId;
    private PerformanceObligationCycleStatus status;

    public PerformanceObligationCycle(
            String code,
            String title,
            String currency,
            double weight,
            String description,
            Map<String, String> attributes,
            String ownerId,
            PerformanceObligationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.weight = weight;
        this.description = description;
        this.attributes = attributes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PerformanceObligationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationCycleStatus status) {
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

    public boolean canMoveTo(PerformanceObligationCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PerformanceObligationCycleStatus.REVOKED || next == PerformanceObligationCycleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PerformanceObligationCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation cycle", code);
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
        return weight;
    }

    public PerformanceObligationCycle copy() {
        return new PerformanceObligationCycle(code, title, currency, weight, description, attributes, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
