package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A legacy cash position quota. Its code is unique within a tenant. */
public final class LegacyCashPositionQuota {
    private String code;
    private String name;
    private String country;
    private final String ownerId;
    private final List<String> tags;
    private final double floorValue;
    private final String counterparty;
    private LegacyCashPositionQuotaStatus status;

    public LegacyCashPositionQuota(
            String code,
            String name,
            String country,
            String ownerId,
            List<String> tags,
            double floorValue,
            String counterparty,
            LegacyCashPositionQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.ownerId = ownerId;
        this.tags = tags;
        this.floorValue = floorValue;
        this.counterparty = counterparty;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public LegacyCashPositionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCashPositionQuotaStatus status) {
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

    public boolean canMoveTo(LegacyCashPositionQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyCashPositionQuotaStatus.IN_PROGRESS || next == LegacyCashPositionQuotaStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LegacyCashPositionQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCashPositionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy cash position quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy cash position quota", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return floorValue;
    }

    public LegacyCashPositionQuota copy() {
        return new LegacyCashPositionQuota(code, name, country, ownerId, tags, floorValue, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
