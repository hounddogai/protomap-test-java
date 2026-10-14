package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a fallback elimination cycle and its current status. */
public final class FallbackEliminationCycle {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final String contactEmail;
    private final String currency;
    private final String category;
    private final double cost;
    private final Map<String, String> attributes;
    private final double principal;
    private FallbackEliminationCycleStatus status;

    public FallbackEliminationCycle(
            String code,
            String name,
            String fiscalPeriod,
            String contactEmail,
            String currency,
            String category,
            double cost,
            Map<String, String> attributes,
            double principal,
            FallbackEliminationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.contactEmail = contactEmail;
        this.currency = currency;
        this.category = category;
        this.cost = cost;
        this.attributes = attributes;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCategory() {
        return category;
    }

    public double getCost() {
        return cost;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getPrincipal() {
        return principal;
    }

    public FallbackEliminationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackEliminationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackEliminationCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackEliminationCycleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackEliminationCycleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackEliminationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback elimination cycle %s cannot move from %s to %s", code, status, next));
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

    public double netTotal() {
        return Math.round((principal - cost) * 100.0) / 100.0;
    }

    public FallbackEliminationCycle copy() {
        return new FallbackEliminationCycle(
                code,
                name,
                fiscalPeriod,
                contactEmail,
                currency,
                category,
                cost,
                attributes,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
