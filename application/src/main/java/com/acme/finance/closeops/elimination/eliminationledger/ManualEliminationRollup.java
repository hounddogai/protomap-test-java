package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual elimination rollup. Its code is unique within a tenant. */
public final class ManualEliminationRollup {
    private String code;
    private String name;
    private final double cost;
    private int createdAt;
    private String country;
    private String currency;
    private final Map<String, String> attributes;
    private final String channel;
    private final int limit;
    private int revision;
    private ManualEliminationRollupStatus status;

    public ManualEliminationRollup(
            String code,
            String name,
            double cost,
            int createdAt,
            String country,
            String currency,
            Map<String, String> attributes,
            String channel,
            int limit,
            int revision,
            ManualEliminationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.createdAt = createdAt;
        this.country = country;
        this.currency = currency;
        this.attributes = attributes;
        this.channel = channel;
        this.limit = limit;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public int getLimit() {
        return limit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ManualEliminationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualEliminationRollupStatus status) {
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

    public boolean canMoveTo(ManualEliminationRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ManualEliminationRollupStatus.RESOLVED || next == ManualEliminationRollupStatus.ARCHIVED;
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
                return next == ManualEliminationRollupStatus.REOPENED || next == ManualEliminationRollupStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ManualEliminationRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualEliminationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual elimination rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "manual elimination rollup", code);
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

    public double weightedVolume() {
        return Math.round((cost - (double) createdAt) * 100.0) / 100.0;
    }

    public ManualEliminationRollup copy() {
        return new ManualEliminationRollup(
                code,
                name,
                cost,
                createdAt,
                country,
                currency,
                attributes,
                channel,
                limit,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
