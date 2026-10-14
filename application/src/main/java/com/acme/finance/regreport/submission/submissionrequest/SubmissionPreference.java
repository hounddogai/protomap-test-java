package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;

/** A submission preference as the submission team keeps it. */
public final class SubmissionPreference {
    private String code;
    private final String name;
    private String fiscalPeriod;
    private String timezone;
    private final String notes;
    private final String phone;
    private final double score;
    private SubmissionPreferenceStatus status;

    public SubmissionPreference(
            String code,
            String name,
            String fiscalPeriod,
            String timezone,
            String notes,
            String phone,
            double score,
            SubmissionPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.timezone = timezone;
        this.notes = notes;
        this.phone = phone;
        this.score = score;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getNotes() {
        return notes;
    }

    public String getPhone() {
        return phone;
    }

    public double getScore() {
        return score;
    }

    public SubmissionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == SubmissionPreferenceStatus.PUBLISHED || next == SubmissionPreferenceStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public SubmissionPreference copy() {
        return new SubmissionPreference(code, name, fiscalPeriod, timezone, notes, phone, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
