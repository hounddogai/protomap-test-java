package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.text.Text;

/** A attestation summary as the attestation team keeps it. */
public final class AttestationSummary {
    private String code;
    private String name;
    private int sequence;
    private double maximum;
    private final String phone;
    private int revision;
    private final double taxRate;
    private final String description;
    private AttestationSummaryStatus status;

    public AttestationSummary(
            String code,
            String name,
            int sequence,
            double maximum,
            String phone,
            int revision,
            double taxRate,
            String description,
            AttestationSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.maximum = maximum;
        this.phone = phone;
        this.revision = revision;
        this.taxRate = taxRate;
        this.description = description;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getDescription() {
        return description;
    }

    public AttestationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationSummaryStatus status) {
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

    public boolean canMoveTo(AttestationSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == AttestationSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AttestationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "attestation summary", code);
    }

    public double netLoad() {
        return Math.round(((double) revision - taxRate) * 100.0) / 100.0;
    }

    public AttestationSummary copy() {
        return new AttestationSummary(code, name, sequence, maximum, phone, revision, taxRate, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
