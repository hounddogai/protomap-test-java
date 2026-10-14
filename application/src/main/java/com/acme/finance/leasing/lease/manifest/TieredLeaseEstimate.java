package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a tiered lease estimate and its current status. */
public final class TieredLeaseEstimate {
    private final String code;
    private String title;
    private final int graceDays;
    private String source;
    private String contactEmail;
    private final boolean active;
    private final double budget;
    private int revision;
    private TieredLeaseEstimateStatus status;

    public TieredLeaseEstimate(
            String code,
            String title,
            int graceDays,
            String source,
            String contactEmail,
            boolean active,
            double budget,
            int revision,
            TieredLeaseEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.source = source;
        this.contactEmail = contactEmail;
        this.active = active;
        this.budget = budget;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public boolean isActive() {
        return active;
    }

    public double getBudget() {
        return budget;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public TieredLeaseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLeaseEstimateStatus status) {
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

    public boolean canMoveTo(TieredLeaseEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TieredLeaseEstimateStatus.IN_REVIEW || next == TieredLeaseEstimateStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(TieredLeaseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered lease estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) revision - (double) graceDays) * 100.0) / 100.0;
    }

    public TieredLeaseEstimate copy() {
        return new TieredLeaseEstimate(code, title, graceDays, source, contactEmail, active, budget, revision, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
