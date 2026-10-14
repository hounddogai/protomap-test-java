package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A bank statement review. Its code is unique within a tenant. */
public final class BankStatementReview {
    private String code;
    private String title;
    private double budget;
    private final int capacity;
    private double threshold;
    private String contactEmail;
    private final Map<String, String> attributes;
    private final boolean active;
    private final String glAccount;
    private final String ledgerCode;
    private final String segment;
    private BankStatementReviewStatus status;

    public BankStatementReview(
            String code,
            String title,
            double budget,
            int capacity,
            double threshold,
            String contactEmail,
            Map<String, String> attributes,
            boolean active,
            String glAccount,
            String ledgerCode,
            String segment,
            BankStatementReviewStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.capacity = capacity;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.active = active;
        this.glAccount = glAccount;
        this.ledgerCode = ledgerCode;
        this.segment = segment;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getCapacity() {
        return capacity;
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

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isActive() {
        return active;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSegment() {
        return segment;
    }

    public BankStatementReviewStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementReviewStatus status) {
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

    public boolean canMoveTo(BankStatementReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BankStatementReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "bank statement review", code);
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

    public double projectedValue() {
        return Math.round((double) capacity * threshold * 100.0) / 100.0;
    }

    public BankStatementReview copy() {
        return new BankStatementReview(
                code,
                title,
                budget,
                capacity,
                threshold,
                contactEmail,
                attributes,
                active,
                glAccount,
                ledgerCode,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
