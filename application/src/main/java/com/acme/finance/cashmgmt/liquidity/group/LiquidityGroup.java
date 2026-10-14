package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A liquidity group as the liquidity team keeps it. */
public final class LiquidityGroup {
    private final String code;
    private String title;
    private final int limit;
    private double weight;
    private final Map<String, String> attributes;
    private final boolean archived;
    private String counterparty;
    private LiquidityGroupStatus status;

    public LiquidityGroup(
            String code,
            String title,
            int limit,
            double weight,
            Map<String, String> attributes,
            boolean archived,
            String counterparty,
            LiquidityGroupStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.weight = weight;
        this.attributes = attributes;
        this.archived = archived;
        this.counterparty = counterparty;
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

    public int getLimit() {
        return limit;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public LiquidityGroupStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityGroupStatus status) {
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

    public boolean canMoveTo(LiquidityGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LiquidityGroupStatus.REJECTED || next == LiquidityGroupStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LiquidityGroupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LiquidityGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double netExposure() {
        return Math.round((double) limit * weight * 100.0) / 100.0;
    }

    public LiquidityGroup copy() {
        return new LiquidityGroup(code, title, limit, weight, attributes, archived, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
