package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A regional nav policy. Its code is unique within a tenant. */
public final class RegionalNavPolicy {
    private final String code;
    private String name;
    private String contactEmail;
    private final int retries;
    private String timezone;
    private final double maximum;
    private final String invoiceRef;
    private final int attempts;
    private final double taxRate;
    private final String label;
    private final List<String> tags;
    private RegionalNavPolicyStatus status;

    public RegionalNavPolicy(
            String code,
            String name,
            String contactEmail,
            int retries,
            String timezone,
            double maximum,
            String invoiceRef,
            int attempts,
            double taxRate,
            String label,
            List<String> tags,
            RegionalNavPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.retries = retries;
        this.timezone = timezone;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.label = label;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getRetries() {
        return retries;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public RegionalNavPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalNavPolicyStatus status) {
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

    public boolean canMoveTo(RegionalNavPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalNavPolicyStatus.IN_REVIEW || next == RegionalNavPolicyStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == RegionalNavPolicyStatus.RESOLVED || next == RegionalNavPolicyStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(RegionalNavPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional nav policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) retries - maximum) * 100.0) / 100.0;
    }

    public RegionalNavPolicy copy() {
        return new RegionalNavPolicy(
                code,
                name,
                contactEmail,
                retries,
                timezone,
                maximum,
                invoiceRef,
                attempts,
                taxRate,
                label,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
