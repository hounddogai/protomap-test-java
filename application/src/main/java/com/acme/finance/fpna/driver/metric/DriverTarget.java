package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;

/** One driver target, with what the planners need to act on it. */
public final class DriverTarget {
    private String code;
    private String name;
    private String label;
    private final int batchSize;
    private final boolean visible;
    private String region;
    private DriverTargetStatus status;

    public DriverTarget(
            String code,
            String name,
            String label,
            int batchSize,
            boolean visible,
            String region,
            DriverTargetStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.batchSize = batchSize;
        this.visible = visible;
        this.region = region;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public DriverTargetStatus getStatus() {
        return status;
    }

    public void setStatus(DriverTargetStatus status) {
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

    public boolean canMoveTo(DriverTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DriverTargetStatus.PUBLISHED || next == DriverTargetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == DriverTargetStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == DriverTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DriverTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public DriverTarget copy() {
        return new DriverTarget(code, name, label, batchSize, visible, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
