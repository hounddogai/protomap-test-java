package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;

/** A schedule proposal. Its code is unique within a tenant. */
public final class ScheduleProposal {
    private String code;
    private final String label;
    private int version;
    private double taxRate;
    private int graceDays;
    private final int revision;
    private int createdAt;
    private ScheduleProposalStatus status;

    public ScheduleProposal(
            String code,
            String label,
            int version,
            double taxRate,
            int graceDays,
            int revision,
            int createdAt,
            ScheduleProposalStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.taxRate = taxRate;
        this.graceDays = graceDays;
        this.revision = revision;
        this.createdAt = createdAt;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ScheduleProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleProposalStatus status) {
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

    public boolean canMoveTo(ScheduleProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) version * (double) graceDays * 100.0) / 100.0;
    }

    public ScheduleProposal copy() {
        return new ScheduleProposal(code, label, version, taxRate, graceDays, revision, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
