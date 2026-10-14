package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;

/** A plan version tier as the plan version team keeps it. */
public final class PlanVersionTier {
    private String code;
    private String label;
    private final boolean approved;
    private int windowDays;
    private final double minimum;
    private final String name;
    private final double principal;
    private int sequence;
    private int version;
    private String region;
    private final int revision;
    private PlanVersionTierStatus status;

    public PlanVersionTier(
            String code,
            String label,
            boolean approved,
            int windowDays,
            double minimum,
            String name,
            double principal,
            int sequence,
            int version,
            String region,
            int revision,
            PlanVersionTierStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.name = name;
        this.principal = principal;
        this.sequence = sequence;
        this.version = version;
        this.region = region;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getRevision() {
        return revision;
    }

    public PlanVersionTierStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionTierStatus status) {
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

    public boolean canMoveTo(PlanVersionTierStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PlanVersionTierStatus.WARMING || next == PlanVersionTierStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round((minimum + principal) * 100.0) / 100.0;
    }

    public PlanVersionTier copy() {
        return new PlanVersionTier(
                code,
                label,
                approved,
                windowDays,
                minimum,
                name,
                principal,
                sequence,
                version,
                region,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
