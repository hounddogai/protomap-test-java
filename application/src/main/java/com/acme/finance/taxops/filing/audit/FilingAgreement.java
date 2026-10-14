package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a filing agreement and its current status. */
public final class FilingAgreement {
    private String code;
    private String label;
    private final List<String> tags;
    private final boolean archived;
    private final double discount;
    private final boolean approved;
    private FilingAgreementStatus status;

    public FilingAgreement(
            String code,
            String label,
            List<String> tags,
            boolean archived,
            double discount,
            boolean approved,
            FilingAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.archived = archived;
        this.discount = discount;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isApproved() {
        return approved;
    }

    public FilingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAgreementStatus status) {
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

    public boolean canMoveTo(FilingAgreementStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingAgreementStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing agreement", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return discount;
    }

    public FilingAgreement copy() {
        return new FilingAgreement(code, label, tags, archived, discount, approved, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
