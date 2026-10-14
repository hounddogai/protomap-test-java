package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;

/** A fallback validation draft. Its code is unique within a tenant. */
public final class FallbackValidationDraft {
    private final String code;
    private String label;
    private String externalRef;
    private String counterparty;
    private final String description;
    private double score;
    private FallbackValidationDraftStatus status;

    public FallbackValidationDraft(
            String code,
            String label,
            String externalRef,
            String counterparty,
            String description,
            double score,
            FallbackValidationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.counterparty = counterparty;
        this.description = description;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public FallbackValidationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackValidationDraftStatus status) {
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

    public boolean canMoveTo(FallbackValidationDraftStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FallbackValidationDraftStatus.FAILED;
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

    public void moveTo(FallbackValidationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback validation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback validation draft", code);
    }

    public double measuredValue() {
        return score;
    }

    public FallbackValidationDraft copy() {
        return new FallbackValidationDraft(code, label, externalRef, counterparty, description, score, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
