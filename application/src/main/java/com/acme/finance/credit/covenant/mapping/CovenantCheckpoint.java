package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;

/** A covenant checkpoint as the covenant team keeps it. */
public final class CovenantCheckpoint {
    private String code;
    private final String name;
    private final String costCenter;
    private String segment;
    private final String country;
    private final double exposure;
    private final int limit;
    private final String title;
    private double floorValue;
    private CovenantCheckpointStatus status;

    public CovenantCheckpoint(
            String code,
            String name,
            String costCenter,
            String segment,
            String country,
            double exposure,
            int limit,
            String title,
            double floorValue,
            CovenantCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.segment = segment;
        this.country = country;
        this.exposure = exposure;
        this.limit = limit;
        this.title = title;
        this.floorValue = floorValue;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public int getLimit() {
        return limit;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public CovenantCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantCheckpointStatus status) {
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

    public boolean canMoveTo(CovenantCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CovenantCheckpointStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "covenant checkpoint", code);
    }

    public double adjustedValue() {
        return Math.round((double) limit * floorValue * 100.0) / 100.0;
    }

    public CovenantCheckpoint copy() {
        return new CovenantCheckpoint(
                code,
                name,
                costCenter,
                segment,
                country,
                exposure,
                limit,
                title,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
