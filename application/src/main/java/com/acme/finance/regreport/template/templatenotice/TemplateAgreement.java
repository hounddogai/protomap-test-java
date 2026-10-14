package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One template agreement, with what the planners need to act on it. */
public final class TemplateAgreement {
    private String code;
    private String label;
    private int endsAt;
    private String fiscalPeriod;
    private final double score;
    private final List<String> tags;
    private TemplateAgreementStatus status;

    public TemplateAgreement(
            String code,
            String label,
            int endsAt,
            String fiscalPeriod,
            double score,
            List<String> tags,
            TemplateAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.score = score;
        this.tags = tags;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public TemplateAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplateAgreementStatus.IN_PROGRESS || next == TemplateAgreementStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round((score - (double) endsAt) * 100.0) / 100.0;
    }

    public TemplateAgreement copy() {
        return new TemplateAgreement(code, label, endsAt, fiscalPeriod, score, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
