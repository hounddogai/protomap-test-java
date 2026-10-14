package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a schedule assignment and its current status. */
public final class ScheduleAssignment {
    private final String code;
    private String label;
    private int valueDate;
    private final boolean active;
    private String ledgerCode;
    private final List<String> tags;
    private final String contactEmail;
    private final String glAccount;
    private int expiresAt;
    private int revision;
    private ScheduleAssignmentStatus status;

    public ScheduleAssignment(
            String code,
            String label,
            int valueDate,
            boolean active,
            String ledgerCode,
            List<String> tags,
            String contactEmail,
            String glAccount,
            int expiresAt,
            int revision,
            ScheduleAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.active = active;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.expiresAt = expiresAt;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ScheduleAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleAssignmentStatus status) {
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

    public boolean canMoveTo(ScheduleAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduleAssignmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScheduleAssignmentStatus.REOPENED || next == ScheduleAssignmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ScheduleAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round(((double) valueDate - (double) revision) * 100.0) / 100.0;
    }

    public ScheduleAssignment copy() {
        return new ScheduleAssignment(
                code,
                label,
                valueDate,
                active,
                ledgerCode,
                tags,
                contactEmail,
                glAccount,
                expiresAt,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
