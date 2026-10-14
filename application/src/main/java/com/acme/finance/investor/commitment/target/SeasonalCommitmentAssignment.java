package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;

/** One seasonal commitment assignment, with what the planners need to act on it. */
public final class SeasonalCommitmentAssignment {
    private String code;
    private final String title;
    private String glAccount;
    private double threshold;
    private final String contactEmail;
    private SeasonalCommitmentAssignmentStatus status;

    public SeasonalCommitmentAssignment(
            String code,
            String title,
            String glAccount,
            double threshold,
            String contactEmail,
            SeasonalCommitmentAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.threshold = threshold;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public SeasonalCommitmentAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCommitmentAssignmentStatus status) {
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

    public boolean canMoveTo(SeasonalCommitmentAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == SeasonalCommitmentAssignmentStatus.RUNNING || next == SeasonalCommitmentAssignmentStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SeasonalCommitmentAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCommitmentAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal commitment assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal commitment assignment", code);
    }

    public double measuredValue() {
        return threshold;
    }

    public SeasonalCommitmentAssignment copy() {
        return new SeasonalCommitmentAssignment(code, title, glAccount, threshold, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
