package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled right of use request and its current status. */
public final class ScheduledRightOfUseRequest {
    private final String code;
    private final String label;
    private final String contactEmail;
    private final double exposure;
    private final String glAccount;
    private final String title;
    private ScheduledRightOfUseRequestStatus status;

    public ScheduledRightOfUseRequest(
            String code,
            String label,
            String contactEmail,
            double exposure,
            String glAccount,
            String title,
            ScheduledRightOfUseRequestStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.exposure = exposure;
        this.glAccount = glAccount;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getExposure() {
        return exposure;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTitle() {
        return title;
    }

    public ScheduledRightOfUseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRightOfUseRequestStatus status) {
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

    public boolean canMoveTo(ScheduledRightOfUseRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ScheduledRightOfUseRequestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScheduledRightOfUseRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRightOfUseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled right of use request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return exposure;
    }

    public ScheduledRightOfUseRequest copy() {
        return new ScheduledRightOfUseRequest(code, label, contactEmail, exposure, glAccount, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
