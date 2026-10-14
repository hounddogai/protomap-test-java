package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a default commitment forecast and its current status. */
public final class DefaultCommitmentForecast {
    private String code;
    private final String title;
    private String ownerId;
    private final Map<String, String> attributes;
    private final double budget;
    private DefaultCommitmentForecastStatus status;

    public DefaultCommitmentForecast(
            String code,
            String title,
            String ownerId,
            Map<String, String> attributes,
            double budget,
            DefaultCommitmentForecastStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.attributes = attributes;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getBudget() {
        return budget;
    }

    public DefaultCommitmentForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCommitmentForecastStatus status) {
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

    public boolean canMoveTo(DefaultCommitmentForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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
                return next == DefaultCommitmentForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DefaultCommitmentForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default commitment forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default commitment forecast", code);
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
        return budget;
    }

    public DefaultCommitmentForecast copy() {
        return new DefaultCommitmentForecast(code, title, ownerId, attributes, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
