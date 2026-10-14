package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pool exception. Its code is unique within a tenant. */
public final class PoolException {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final String segment;
    private final String country;
    private final double cost;
    private PoolExceptionStatus status;

    public PoolException(
            String code,
            String name,
            Map<String, String> attributes,
            String segment,
            String country,
            double cost,
            PoolExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.segment = segment;
        this.country = country;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }

    public double getCost() {
        return cost;
    }

    public PoolExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PoolExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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
        return cost;
    }

    public PoolException copy() {
        return new PoolException(code, name, attributes, segment, country, cost, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
