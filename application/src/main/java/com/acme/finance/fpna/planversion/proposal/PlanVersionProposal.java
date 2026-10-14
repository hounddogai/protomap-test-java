package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.text.Text;

/** A plan version proposal. Its code is unique within a tenant. */
public final class PlanVersionProposal {
    private final String code;
    private final String name;
    private final double fxRate;
    private final String summary;
    private int updatedAt;
    private PlanVersionProposalStatus status;

    public PlanVersionProposal(
            String code,
            String name,
            double fxRate,
            String summary,
            int updatedAt,
            PlanVersionProposalStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.summary = summary;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PlanVersionProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionProposalStatus status) {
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

    public boolean canMoveTo(PlanVersionProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionProposalStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == PlanVersionProposalStatus.PUBLISHED;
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

    public void moveTo(PlanVersionProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) updatedAt * fxRate * 100.0) / 100.0;
    }

    public PlanVersionProposal copy() {
        return new PlanVersionProposal(code, name, fxRate, summary, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
