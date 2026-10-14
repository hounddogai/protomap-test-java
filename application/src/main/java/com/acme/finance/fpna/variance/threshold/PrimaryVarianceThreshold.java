package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.text.Text;

/** One primary variance threshold, with what the planners need to act on it. */
public final class PrimaryVarianceThreshold {
    private String code;
    private String name;
    private int revision;
    private double interestRate;
    private final String contactEmail;
    private int sequence;
    private String title;
    private PrimaryVarianceThresholdStatus status;

    public PrimaryVarianceThreshold(
            String code,
            String name,
            int revision,
            double interestRate,
            String contactEmail,
            int sequence,
            String title,
            PrimaryVarianceThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.interestRate = interestRate;
        this.contactEmail = contactEmail;
        this.sequence = sequence;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PrimaryVarianceThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVarianceThresholdStatus status) {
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

    public boolean canMoveTo(PrimaryVarianceThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryVarianceThresholdStatus.STOPPED;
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
                return next == PrimaryVarianceThresholdStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryVarianceThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary variance threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) sequence - (double) revision) * 100.0) / 100.0;
    }

    public PrimaryVarianceThreshold copy() {
        return new PrimaryVarianceThreshold(code, name, revision, interestRate, contactEmail, sequence, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
