package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;

/** A pending lease proposal as the lease team keeps it. */
public final class PendingLeaseProposal {
    private String code;
    private String title;
    private final double minimum;
    private double budget;
    private final int quantity;
    private int durationMinutes;
    private final boolean approved;
    private final double margin;
    private String region;
    private final String source;
    private PendingLeaseProposalStatus status;

    public PendingLeaseProposal(
            String code,
            String title,
            double minimum,
            double budget,
            int quantity,
            int durationMinutes,
            boolean approved,
            double margin,
            String region,
            String source,
            PendingLeaseProposalStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.budget = budget;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.approved = approved;
        this.margin = margin;
        this.region = region;
        this.source = source;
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

    public double getMinimum() {
        return minimum;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getMargin() {
        return margin;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSource() {
        return source;
    }

    public PendingLeaseProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLeaseProposalStatus status) {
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

    public boolean canMoveTo(PendingLeaseProposalStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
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
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingLeaseProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending lease proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round(budget * (double) durationMinutes * 100.0) / 100.0;
    }

    public PendingLeaseProposal copy() {
        return new PendingLeaseProposal(
                code,
                title,
                minimum,
                budget,
                quantity,
                durationMinutes,
                approved,
                margin,
                region,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
