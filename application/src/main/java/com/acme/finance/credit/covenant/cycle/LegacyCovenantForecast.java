package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a legacy covenant forecast and its current status. */
public final class LegacyCovenantForecast {
    private final String code;
    private String title;
    private final Map<String, String> attributes;
    private final double cost;
    private final int sequence;
    private final String contactEmail;
    private final boolean active;
    private LegacyCovenantForecastStatus status;

    public LegacyCovenantForecast(
            String code,
            String title,
            Map<String, String> attributes,
            double cost,
            int sequence,
            String contactEmail,
            boolean active,
            LegacyCovenantForecastStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.cost = cost;
        this.sequence = sequence;
        this.contactEmail = contactEmail;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public int getSequence() {
        return sequence;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public boolean isActive() {
        return active;
    }

    public LegacyCovenantForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCovenantForecastStatus status) {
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

    public boolean canMoveTo(LegacyCovenantForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyCovenantForecastStatus.ACTIVE || next == LegacyCovenantForecastStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LegacyCovenantForecastStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCovenantForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy covenant forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double projectedTotal() {
        return Math.round(cost * (double) sequence * 100.0) / 100.0;
    }

    public LegacyCovenantForecast copy() {
        return new LegacyCovenantForecast(code, title, attributes, cost, sequence, contactEmail, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
