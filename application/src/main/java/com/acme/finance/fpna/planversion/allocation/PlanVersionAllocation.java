package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;

/** One plan version allocation, with what the planners need to act on it. */
public final class PlanVersionAllocation {
    private String code;
    private final String name;
    private final int tenorDays;
    private final String segment;
    private String source;
    private final double ratio;
    private double margin;
    private double fxRate;
    private final double exposure;
    private final String ownerId;
    private PlanVersionAllocationStatus status;

    public PlanVersionAllocation(
            String code,
            String name,
            int tenorDays,
            String segment,
            String source,
            double ratio,
            double margin,
            double fxRate,
            double exposure,
            String ownerId,
            PlanVersionAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.segment = segment;
        this.source = source;
        this.ratio = ratio;
        this.margin = margin;
        this.fxRate = fxRate;
        this.exposure = exposure;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSegment() {
        return segment;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PlanVersionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionAllocationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PlanVersionAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round((double) tenorDays * fxRate * 100.0) / 100.0;
    }

    public PlanVersionAllocation copy() {
        return new PlanVersionAllocation(
                code,
                name,
                tenorDays,
                segment,
                source,
                ratio,
                margin,
                fxRate,
                exposure,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
