package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;

/** One pending provision profile, with what the planners need to act on it. */
public final class PendingProvisionProfile {
    private final String code;
    private final String title;
    private final double score;
    private final String externalRef;
    private final boolean approved;
    private final String contactEmail;
    private PendingProvisionProfileStatus status;

    public PendingProvisionProfile(
            String code,
            String title,
            double score,
            String externalRef,
            boolean approved,
            String contactEmail,
            PendingProvisionProfileStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.externalRef = externalRef;
        this.approved = approved;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public PendingProvisionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PendingProvisionProfileStatus status) {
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

    public boolean canMoveTo(PendingProvisionProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingProvisionProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingProvisionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending provision profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending provision profile", code);
    }

    public double measuredValue() {
        return score;
    }

    public PendingProvisionProfile copy() {
        return new PendingProvisionProfile(code, title, score, externalRef, approved, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
