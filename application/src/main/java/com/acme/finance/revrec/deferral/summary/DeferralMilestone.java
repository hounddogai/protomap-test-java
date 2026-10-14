package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.text.Text;

/** The record of a deferral milestone and its current status. */
public final class DeferralMilestone {
    private String code;
    private final String title;
    private int revision;
    private int endsAt;
    private final String contactEmail;
    private DeferralMilestoneStatus status;

    public DeferralMilestone(
            String code,
            String title,
            int revision,
            int endsAt,
            String contactEmail,
            DeferralMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.endsAt = endsAt;
        this.contactEmail = contactEmail;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public DeferralMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralMilestoneStatus status) {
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

    public boolean canMoveTo(DeferralMilestoneStatus next) {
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
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(DeferralMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) endsAt - (double) revision) * 100.0) / 100.0;
    }

    public DeferralMilestone copy() {
        return new DeferralMilestone(code, title, revision, endsAt, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
