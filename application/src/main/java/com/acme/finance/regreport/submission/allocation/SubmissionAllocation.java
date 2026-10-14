package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;

/** A submission allocation as the submission team keeps it. */
public final class SubmissionAllocation {
    private String code;
    private String title;
    private double maximum;
    private final int sequence;
    private final double margin;
    private int startsAt;
    private final double interestRate;
    private final int retries;
    private String country;
    private SubmissionAllocationStatus status;

    public SubmissionAllocation(
            String code,
            String title,
            double maximum,
            int sequence,
            double margin,
            int startsAt,
            double interestRate,
            int retries,
            String country,
            SubmissionAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.sequence = sequence;
        this.margin = margin;
        this.startsAt = startsAt;
        this.interestRate = interestRate;
        this.retries = retries;
        this.country = country;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMargin() {
        return margin;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRetries() {
        return retries;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public SubmissionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionAllocationStatus status) {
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

    public boolean canMoveTo(SubmissionAllocationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionAllocationStatus.REOPENED;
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

    public void moveTo(SubmissionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedVolume() {
        return Math.round(interestRate * (double) sequence * 100.0) / 100.0;
    }

    public SubmissionAllocation copy() {
        return new SubmissionAllocation(
                code,
                title,
                maximum,
                sequence,
                margin,
                startsAt,
                interestRate,
                retries,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
