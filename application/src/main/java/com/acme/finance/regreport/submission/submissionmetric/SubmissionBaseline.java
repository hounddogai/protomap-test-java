package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A submission baseline as the submission team keeps it. */
public final class SubmissionBaseline {
    private final String code;
    private final String label;
    private final int retries;
    private final String invoiceRef;
    private final Map<String, String> attributes;
    private final String segment;
    private final double taxRate;
    private SubmissionBaselineStatus status;

    public SubmissionBaseline(
            String code,
            String label,
            int retries,
            String invoiceRef,
            Map<String, String> attributes,
            String segment,
            double taxRate,
            SubmissionBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.invoiceRef = invoiceRef;
        this.attributes = attributes;
        this.segment = segment;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSegment() {
        return segment;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public SubmissionBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionBaselineStatus status) {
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

    public boolean canMoveTo(SubmissionBaselineStatus next) {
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
                return next == SubmissionBaselineStatus.RUNNING || next == SubmissionBaselineStatus.FAILED;
            }
            case RUNNING -> {
                return next == SubmissionBaselineStatus.DONE || next == SubmissionBaselineStatus.FAILED;
            }
            case DONE -> {
                return next == SubmissionBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission baseline", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedLoad() {
        return Math.round((double) retries * taxRate * 100.0) / 100.0;
    }

    public SubmissionBaseline copy() {
        return new SubmissionBaseline(code, label, retries, invoiceRef, attributes, segment, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
