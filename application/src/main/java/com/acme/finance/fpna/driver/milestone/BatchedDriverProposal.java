package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a batched driver proposal and its current status. */
public final class BatchedDriverProposal {
    private final String code;
    private final String title;
    private final double exposure;
    private final int tenorDays;
    private final String reviewer;
    private final String contactEmail;
    private final double floorValue;
    private final String unit;
    private BatchedDriverProposalStatus status;

    public BatchedDriverProposal(
            String code,
            String title,
            double exposure,
            int tenorDays,
            String reviewer,
            String contactEmail,
            double floorValue,
            String unit,
            BatchedDriverProposalStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
        this.contactEmail = contactEmail;
        this.floorValue = floorValue;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public BatchedDriverProposalStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedDriverProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedDriverProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedDriverProposalStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == BatchedDriverProposalStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedDriverProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched driver proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round((exposure + (double) tenorDays) * 100.0) / 100.0;
    }

    public BatchedDriverProposal copy() {
        return new BatchedDriverProposal(
                code,
                title,
                exposure,
                tenorDays,
                reviewer,
                contactEmail,
                floorValue,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
