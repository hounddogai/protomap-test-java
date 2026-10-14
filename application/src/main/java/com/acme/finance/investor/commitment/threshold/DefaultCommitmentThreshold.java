package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.text.Text;

/** A default commitment threshold as the commitment team keeps it. */
public final class DefaultCommitmentThreshold {
    private String code;
    private String title;
    private int revision;
    private final boolean approved;
    private final String name;
    private DefaultCommitmentThresholdStatus status;

    public DefaultCommitmentThreshold(
            String code,
            String title,
            int revision,
            boolean approved,
            String name,
            DefaultCommitmentThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.approved = approved;
        this.name = name;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getName() {
        return name;
    }

    public DefaultCommitmentThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCommitmentThresholdStatus status) {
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

    public boolean canMoveTo(DefaultCommitmentThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultCommitmentThresholdStatus.DONE || next == DefaultCommitmentThresholdStatus.FAILED;
            }
            case DONE -> {
                return next == DefaultCommitmentThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DefaultCommitmentThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default commitment threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "default commitment threshold", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public DefaultCommitmentThreshold copy() {
        return new DefaultCommitmentThreshold(code, title, revision, approved, name, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
