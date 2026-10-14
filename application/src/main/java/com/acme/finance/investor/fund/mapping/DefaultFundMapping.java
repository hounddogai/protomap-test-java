package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A default fund mapping as the fund team keeps it. */
public final class DefaultFundMapping {
    private String code;
    private final String name;
    private double floorValue;
    private final boolean active;
    private final int graceDays;
    private final int valueDate;
    private final List<String> tags;
    private final int quantity;
    private int version;
    private final String entityCode;
    private String reviewer;
    private DefaultFundMappingStatus status;

    public DefaultFundMapping(
            String code,
            String name,
            double floorValue,
            boolean active,
            int graceDays,
            int valueDate,
            List<String> tags,
            int quantity,
            int version,
            String entityCode,
            String reviewer,
            DefaultFundMappingStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.active = active;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.tags = tags;
        this.quantity = quantity;
        this.version = version;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public DefaultFundMappingStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultFundMappingStatus status) {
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

    public boolean canMoveTo(DefaultFundMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(DefaultFundMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default fund mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round((double) quantity * (double) version * 100.0) / 100.0;
    }

    public DefaultFundMapping copy() {
        return new DefaultFundMapping(
                code,
                name,
                floorValue,
                active,
                graceDays,
                valueDate,
                tags,
                quantity,
                version,
                entityCode,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
