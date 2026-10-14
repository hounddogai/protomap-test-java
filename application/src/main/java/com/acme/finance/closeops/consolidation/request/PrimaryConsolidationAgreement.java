package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary consolidation agreement. Its code is unique within a tenant. */
public final class PrimaryConsolidationAgreement {
    private String code;
    private String title;
    private final int retries;
    private final Map<String, String> attributes;
    private final double taxRate;
    private String source;
    private final boolean approved;
    private PrimaryConsolidationAgreementStatus status;

    public PrimaryConsolidationAgreement(
            String code,
            String title,
            int retries,
            Map<String, String> attributes,
            double taxRate,
            String source,
            boolean approved,
            PrimaryConsolidationAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.attributes = attributes;
        this.taxRate = taxRate;
        this.source = source;
        this.approved = approved;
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

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public boolean isApproved() {
        return approved;
    }

    public PrimaryConsolidationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryConsolidationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryConsolidationAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PrimaryConsolidationAgreementStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryConsolidationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary consolidation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double effectiveExposure() {
        return Math.round(taxRate * (double) retries * 100.0) / 100.0;
    }

    public PrimaryConsolidationAgreement copy() {
        return new PrimaryConsolidationAgreement(code, title, retries, attributes, taxRate, source, approved, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
