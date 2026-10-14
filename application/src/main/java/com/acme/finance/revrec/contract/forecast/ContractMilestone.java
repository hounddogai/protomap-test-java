package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A contract milestone. Its code is unique within a tenant. */
public final class ContractMilestone {
    private String code;
    private String name;
    private int batchSize;
    private final String description;
    private final String region;
    private final Map<String, String> attributes;
    private final int tenorDays;
    private final String ownerId;
    private ContractMilestoneStatus status;

    public ContractMilestone(
            String code,
            String name,
            int batchSize,
            String description,
            String region,
            Map<String, String> attributes,
            int tenorDays,
            String ownerId,
            ContractMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.description = description;
        this.region = region;
        this.attributes = attributes;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getDescription() {
        return description;
    }

    public String getRegion() {
        return region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ContractMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ContractMilestoneStatus status) {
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

    public boolean canMoveTo(ContractMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ContractMilestoneStatus.COMPLETED || next == ContractMilestoneStatus.CANCELLED;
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

    public void moveTo(ContractMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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
        return Math.round((double) batchSize * (double) tenorDays * 100.0) / 100.0;
    }

    public ContractMilestone copy() {
        return new ContractMilestone(
                code,
                name,
                batchSize,
                description,
                region,
                attributes,
                tenorDays,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
