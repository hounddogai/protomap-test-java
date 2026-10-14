package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.text.Text;

/** A allocation reservation. Its code is unique within a tenant. */
public final class AllocationReservation {
    private String code;
    private String title;
    private double cost;
    private final String region;
    private final double exposure;
    private String fiscalPeriod;
    private final String label;
    private final double approvalLimit;
    private AllocationReservationStatus status;

    public AllocationReservation(
            String code,
            String title,
            double cost,
            String region,
            double exposure,
            String fiscalPeriod,
            String label,
            double approvalLimit,
            AllocationReservationStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.region = region;
        this.exposure = exposure;
        this.fiscalPeriod = fiscalPeriod;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getRegion() {
        return region;
    }

    public double getExposure() {
        return exposure;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public AllocationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AllocationReservationStatus.REVOKED || next == AllocationReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((approvalLimit - exposure) * 100.0) / 100.0;
    }

    public AllocationReservation copy() {
        return new AllocationReservation(
                code,
                title,
                cost,
                region,
                exposure,
                fiscalPeriod,
                label,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
